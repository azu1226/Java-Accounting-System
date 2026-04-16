package kadai01;

import java.time.LocalDate;

public class History {
    private String currencyName;
    private LocalDate date; //日付
    private boolean type; // false=支出 true=収入
    private long money; //金額


    public History(LocalDate date, boolean type, long money, String currencyName) {
        this.date = date;
        this.type = type;
        this.money = money;
        this.currencyName = currencyName;
    }


    //ゲッター Genpon用
    public boolean isType() {
        return type;
    }

    public long getMoney() {
        return money;
    }

    @Override //合体用
    public String toString() {
        String sign = (this.type) ? "+" : "-";
        return date + " " + sign + " " + String.format("%,d", money) + this.currencyName;
    }

    //分解する用
    public static History fromString(String line, String currencyName) {
        try {
            String[] parts = line.split(" "); //カット
            LocalDate date = LocalDate.parse((parts[0]));
            boolean type = parts[1].equals("+");
            long money = Long.parseLong(parts[2].replace(",", "").replace(currencyName, ""));
            return new History(date, type, money, currencyName);

        } catch (Exception error) {
            return null; //一旦はnullを返すがMain(Stream側)で排除できる
        }
    }
}

