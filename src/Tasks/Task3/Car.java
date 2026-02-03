package Tasks.Task3;

public class Car
{
    public String name;
    public int year;
    public double price;
    public String color;
    public double engineVolume;
    public String ownerName;
    public String ownerAddress;
    public String number;

    public Car(String name, int year, double price, String color, double engineVolume, String ownerName, String ownerAddress, String number) {
        this.name = name;
        this.year = year;
        this.price = price;
        this.color = color;
        this.engineVolume = engineVolume;
        this.ownerName = ownerName;
        this.ownerAddress = ownerAddress;
        this.number = number;
    }

    @Override
    public String toString() {
        return "Car{" +
                "name='" + name + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", color='" + color + '\'' +
                ", engineVolume=" + engineVolume +
                ", ownerName='" + ownerName + '\'' +
                ", ownerAddress='" + ownerAddress + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}
