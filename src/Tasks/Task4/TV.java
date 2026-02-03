package Tasks.Task4;

public class TV
{
    public String model;
    public int year;
    public double price;
    public double diagonal;
    public String producer;

    public TV(String model, int year, double price, double diagonal, String producer) {
        this.model = model;
        this.year = year;
        this.price = price;
        this.diagonal = diagonal;
        this.producer = producer;
    }

    @Override
    public String toString() {
        return "TV{" +
                "model='" + model + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", diagonal=" + diagonal +
                ", producer='" + producer + '\'' +
                '}';
    }
}
