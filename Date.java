public class Date{

private int day;
private int month;
private int year;

//Parametrized Constructor
public Date (int day ,int month,int year){
this.day=day;
this.month=month;
this.year=year;
}

//Copy Constructor 

public Date(Date other){
this.day=other.day;
this.month=other.month;
this.year=other.year;
}

// Setter  and Getter functions

public void setday(int day){
this.day=day;}

public int getday(){
return day;
}

public void setmonth(int month){
this.month=month;
}

public int getmonth(){
return month;
}

public void setyear(int year){
this.year=year;}

public int getyear(){
return year;
}

// toString 
public String toString() {
    return String.format("%02d-%02d-%04d", day, month, year);
}
// Equals function
//public boolean equals(Object other){
//return false;
//}

}