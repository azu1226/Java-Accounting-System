package kadai01;

import java.time.LocalDate;
import java.util.ArrayList; //履歴用

public class Genpon {
    private ArrayList<History>historyList = new ArrayList<>();
    private String currencyName; //通貨の名前
    private long totalMoney; //入力前の残高
    private long realMoney = 0; //入力後の残高
    private long targetAmount; //目標金額
    private long amount = 0; //目標金額まで
    private long totalSpend = 0; //支出合計
    private long totalDeposit = 0; //収入合計


    /*変更・修正の可能性があるのでfinalはなし
    収入より支出のほうが入力回数が多いので入力時は支出が先表示、表示は収入が先表示*/
    //メソッド

    //コンストラクタ
    public Genpon(String currencyName, long totalMoney,long targetAmount){
        this.currencyName = currencyName;
        this.totalMoney = totalMoney;
        this.targetAmount = targetAmount;
    }

    //ゲッター
    public ArrayList<History>getHistoryList(){
        return this.historyList;
    }
    public String getCurrencyName() {
        return this.currencyName;
    }

    //支出・収入計算用：ドメインメソッド（セッター△）
    public void spend(LocalDate date, long money){
        this.totalSpend += money; //合計支出 + 支出
        this.realMoney = totalMoney - totalSpend + totalDeposit; //所持金 -+ 収支
        this.amount = this.targetAmount - this.realMoney; //目標金額まであと...： - 残高
        historyList.add(new History(date,false,money,currencyName));
    }
    public void deposit(LocalDate date,long money){
        this.totalDeposit += money; //合計収入 + 収入
        this.realMoney = totalMoney + totalDeposit - totalSpend; //所持金 +- 収支
        this.amount = this.targetAmount - this.realMoney; //目標金額まであと...： + 残高
        historyList.add(new History(date,true,money,currencyName));
    }



    //表示用：ドメインメソッド（ゲッター△）
    public void total (){ //★１
        System.out.println("残高：" + String.format("%,d",totalMoney) + currencyName);
        System.out.println("目標金額：" + String.format("%,d",targetAmount));
        System.out.println("収入：" + "+" + String.format("%,d",totalDeposit) + currencyName);
        System.out.println("支出：" + "-" + String.format("%,d",totalSpend) + currencyName);
        System.out.println("入力後の残高：" + String.format("%,d",realMoney));
        System.out.println("目標金額まであと" + String.format("%,d",amount) + currencyName ); //★表示は収入が先表示
    }

    //読み込んだ履歴から計算をリフレッシュする用
    public void refreshTotal(){
        this.totalSpend = 0;
        this.totalDeposit = 0;

        for (History h : historyList){
            if(h.isType()){ //true＝収入 false=支出
                this.totalDeposit += h.getMoney();
            }else{
                this.totalSpend += h.getMoney();
            }
        }
        this.realMoney = totalMoney + totalDeposit - totalSpend;
        this.amount = this.targetAmount - this.realMoney;
    }

    public void showHistory(){
        System.out.println(("====== 履歴一覧 ======"));
        for ( History h : historyList ){
            System.out.println(h.toString());
        }
    }
}
