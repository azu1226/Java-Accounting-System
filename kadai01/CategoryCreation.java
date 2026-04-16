package kadai01;

public class CategoryCreation extends Genpon {
    public String title;

    public void total(){
        System.out.println("―――― " + title + " ――――");
        super.total();
    }

    public CategoryCreation(String title, String currencyName, long totalMoney,long targetAmount) {
        super(currencyName,totalMoney,targetAmount);
        this.title = title;
    }
}
