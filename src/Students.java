public class Students {

    int id;
    String name;
    //reference variable
    Address address;
    public Students(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;

    }

    public void getInfo(){
        System.out.println("ID: "+this.id);
        System.out.println("Name: "+this.name);
        System.out.println("Address: "+this.address.city);
        System.out.println("Street: "+this.address.street);



    }

}
