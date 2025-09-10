package array;

public class player {

	String name;
	String country;
	String skills;
	
public player(String name,String country,String skills) {
	this.name=name;
	this.country=country;
	this.skills=skills;	
}
public void displayPlayerInfo() {
	System.out.println("Name:"+name);
	System.out.println("Country:"+country);
	System.out.println("Skills:"+skills);
}
public static void main(String[]args) {
	
}

}