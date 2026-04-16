package kadai01;

import java.util.Scanner;
import java.util.ArrayList;

//日付用
import java.time.LocalDate; //カレンダーの日付保持
import java.time.format.DateTimeFormatter; //どういう形式で読み書きするか
import java.time.format.ResolverStyle; //ルールの厳しさ

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        ArrayList<CategoryCreation> category = new ArrayList<>();

        //リスト追加
        category.add(new CategoryCreation("銀行", "円", 1000000, 2000000));
        category.add(new CategoryCreation("ゲーム", "ドル", 2000000000, 5000000000L));
        category.add(new CategoryCreation("お小遣い", "円", 50000, 1000000));


        //====== 前回の履歴を読み込む用 ======
        FileManager.loadHistory(category);

        //====== 種別選択 ======
        while (true) {

            CategoryCreation target = category.get(0); //null回避

            while (true) {
                try {
                    System.out.println("種別は？");
                    for (int i = 0; i < category.size(); i++) {
                        System.out.print((i + 1) + "：" + category.get(i).title + " ");
                    }
                    System.out.println();

                    int categories = scan.nextInt() - 1; //表記とインデックスが違うので帳尻合わせ
                    target = category.get(categories); //入力された数値をインデックスとしてセット
                    break;

                } catch (IndexOutOfBoundsException error) {
                    System.out.println("【エラー】番号を正しく入力してください"); //インデックス外だった場合
                } catch (Exception error) {
                    System.out.println("【エラー】数字(整数)を入力してください");
                    scan.nextLine(); //文字を捨てる(リセットする）用
                    //scan.next() だと123 456のようにスペースが入ってると１つ分しか処理できない
                }
            }

            //====== 収支選択 ======
            int select = 0;
            while (true) {
                try {

                    System.out.println("1：支出　2：収入");
                    select = scan.nextInt();

                    if (select == 1 || select == 2) {
                        break;
                    }
                    System.out.println("【エラー】1か2を入力してください");

                } catch (Exception error) {
                    System.out.println("【エラー】数字(1か2)を入力してください");
                    scan.nextLine();
                }
            }

            //====== 日付入力指示 ======
            DateTimeFormatter dayform = DateTimeFormatter.ofPattern("uuuu/M/d") //ofPattern = 自分で決めたルール指定
                    .withResolverStyle(ResolverStyle.STRICT); //STRICT = ルールを厳格に設定
            /*  小文字のmはminute(分)になる
                y (Year-of-era)とu(Year)の違いは紀元前をマイナスの数字として扱えるかどうからしい（not理解)
                日付チェックを「超厳格（STRICT）」に設定したのでyを使ってしまうと
                Javaが「y だと時代設定が曖昧で計算ミスするかもだからuを使ったほうがいいよ」と勧めてくる*/

            LocalDate date = LocalDate.now();

            while(true){
            try {
                System.out.println("日付：");
                String day = scan.next();

                if(day.split("/").length == 2){ //　"/"で区切ったときのパーツの数
                    int year = LocalDate.now().getYear(); //入力時の年を取得
                    day = year + "/" + day;
            }

                date = LocalDate.parse(day, dayform); //dayをdayformの形に変換、チェック
                break;
            }catch(Exception error){
                System.out.println("【エラー】yyyy/m/dの形式で入力してね");
            }
            }

            //====== 金額入力指示 ======
            long money = 0;
            while (true) {
                try {
                    System.out.print("金額：");
                    money = scan.nextLong(); //入出金額

                    if (money > 0) {
                        break;
                    }
                    System.out.println("【エラー】0以下になっています。");
                    System.out.println("    正しい金額を入力してください。");

                } catch (Exception error) {
                    System.out.println("金額(整数)を入力してください。");
                    scan.nextLine();
                }
            }

            switch (select) {
                case 1:
                    target.spend(date, money);
                    break;
                case 2:
                    target.deposit(date, money);
                    break;
            }

            target.total();
            target.showHistory();

            //====== 継続 or 終了 ======
            int yesno = 0;
            while(true) {
                try {
                    System.out.println("入力を続けますか？");
                    System.out.println("1：はい　2：いいえ");
                    yesno = scan.nextInt();
                    if (yesno == 1 || yesno == 2) {
                        break;
                    }
                    System.out.println("【エラー】1か2を入力してください");

                } catch (Exception error) {
                    System.out.println("【エラー】数字(1か2)を入力してください");
                    scan.nextLine();
                }
            }

            //====== 2:いいえ → 保存指示 ======
                if (yesno == 2) {
                    FileManager.saveHistory(category);
                    System.out.println("====== すべての保存が完了しました ======");
                    break; //1：はい　の場合、次のループへ
                }
        }
    }
}


