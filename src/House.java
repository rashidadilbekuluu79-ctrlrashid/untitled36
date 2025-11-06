public class House {
    private String address;
    private int numberOfRooms;
    private int area;

    public House() {
    }

    public House(String address, int numberOfRooms, int area) {
        this.address = address;
        this.numberOfRooms = numberOfRooms;
        this.area = area;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        this.area = area;
    }

    public int calculatePrice(int araesum){
        System.out.println("уйдун басы");
        return araesum*area;
    }

    @Override
    public String toString() {
        return "House" +
                "\naddress=" + address +
                "\nnumberOfRooms=" + numberOfRooms +
                "\narea=" + area ;
    }
}
