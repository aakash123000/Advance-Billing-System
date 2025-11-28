package model;

public class Productmodel {
    private String Proid;
    private String Proname;
    private int Proquantity;
    private double Proprice;
    private double totalamt;

    public double getTotalamt() {
        return totalamt;
    }

    public void setTotalamt(double totalamt) {
        this.totalamt = totalamt;
    }

    public String getProid() {
        return Proid;
    }

    public void setProid(String Proid) {
        this.Proid = Proid;
    }

    public String getProname() {
        return Proname;
    }

    public void setProname(String Proname) {
        this.Proname = Proname;
    }

    public int getProquantity() {
        return Proquantity;
    }

    public void setProquantity(int Proquantity) {
        this.Proquantity = Proquantity;
    }

    public double getProprice() {
        return Proprice;
    }

    public void setProprice(double Proprice) {
        this.Proprice = Proprice;
    }
}