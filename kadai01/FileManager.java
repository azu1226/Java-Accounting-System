package kadai01;

import java.util.ArrayList;
import java.util.Objects; //Object::nonNullを使うために必要

//書き込み用　io使用　※古い
import java.io.FileWriter; //指定したファイルに接続、書き込み
import java.io.BufferedWriter; //データをバッファにまとめて一気に書き込む用
import java.io.PrintWriter; //改行や書式を簡単に使えるようにしてくれる

//読み込み用 nio使用　※新しい
import java.nio.file.Path;  //住所を扱うクラス
import java.nio.file.Paths; //住所を作るためのクラス
import java.nio.file.Files; //ファイルを操作（読み書き）するクラス

import java.util.stream.Stream; //データの集合（リスト・配列）をまとめて処理するための機能

public class FileManager {

    //====== 前回の履歴を読み込む用 ======
    public static void loadHistory(ArrayList<CategoryCreation> category) {

        System.out.println("====== データを復元中... ======");
        for (CategoryCreation c : category) {
            Path path = Paths.get(c.title + ".txt"); //住所を作成

            if (Files.exists(path)) { //ファイルがあるかのチェック
                try (Stream<String> lines = Files.lines(path)) { //ファイル全行を出す

                    lines.skip(1)

                            //文字列をHistoryオブジェクトに作り替える
                            .map(line -> History.fromString(line, c.getCurrencyName()))

                            //nullを取り除く
                            .filter(Objects::nonNull)

                            //加工が終わったものをリストに入れる
                            .forEach(h -> c.getHistoryList().add(h));
                    //ラムダ式：　(引数) -> {処理} この引数に対しての処理の指示

                    c.refreshTotal();

                    System.out.println(c.title + "のデータを読み込みました");
                } catch (Exception error) {
                    System.out.println("【エラー】" + c.title + "の復元に失敗しました");
                }
            }
        }
    }

    public static void saveHistory(ArrayList<CategoryCreation> category) {

        //====== 保存指示 ======

        System.out.println("====== 履歴を保存しています... ======");

        for (CategoryCreation c : category) {
            String fileName = c.title + ".txt";
                        /*PC内に保存したい場合は、
                         String fileName = "C:\\Users\\あなたのユーザー名\\Desktop\\" c.title + ".txt";
                         こんな形に記載すればOK*/

            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(fileName)))) {
                pw.println("---- " + c.title + "履歴一覧 ----"); //ファイルの見出し

                for (History h : c.getHistoryList()) {
                    pw.println(h.toString());
                }
                System.out.println(fileName + "に保存しました。");
            } catch (Exception error) {
                System.out.println("【エラー】" + fileName + "の保存に失敗しました");
            }
        }
    }
}
