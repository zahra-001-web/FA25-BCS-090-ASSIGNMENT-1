public class Lab{
 //public static void main(String args[]){
  private static int counter=0;
  private static int ID_PREFIX;

private int id;
private String universityName;
private String departmentName;
private String sectionName;
private String labName;
private int totalComputers;
private int bookedComputers;
Date labDate;

//Default constructor
public Lab(){
this("CS",30,25,new Date(1,3,26));
           }
// Parametrized constructors
// Constructor 1
public Lab(String labName, int totalComputers,int bookedComputers,Date labDate)
{
counter++;
this.id=counter;
this.labName=labName;
this.totalComputers=totalComputers;
this.bookedComputers=bookedComputers;
this.labDate=new Date(labDate);
           }

// Contructor 2

public Lab( String departmentName,String sectionName)
{
this.departmentName=departmentName;
this.sectionName=sectionName;
           }
// Copy Constructor
public Lab(Lab l){
counter++;
this.id=counter;
this.labName=l.labName;
this.totalComputers=l.totalComputers;
this.bookedComputers=l.bookedComputers;
this.departmentName = l.departmentName;
this.sectionName = l.sectionName;
           }

// counter

public static int getCreatedCount() {
        return counter;
    }
//setter and getter function

public void setid(int id){
this.id=id;
}

public int getid(){
return id;
}

public void setuniversityName(String universityName){
this.universityName=universityName;
}

public String getuniversityName(){
return universityName;
}

public void setdepartmentName(String departmentName){
this.departmentName=departmentName;
}

public String getdepartmentName(){
return departmentName;
}

public void setsectionName(String sectionName){
this.sectionName=sectionName;
}

public String getsectionName(){
return sectionName;
}

public void setlabName(String  labName){
this. labName= labName;
}

public String getlabName(){
return  labName;
}

public void settotalComputers(int totalComputers){
this.totalComputers=totalComputers;
}

public int gettotalComputers(){
return totalComputers;
}

public void setbookedComputers(int bookedComputers){
this.bookedComputers=bookedComputers;
}

public int getbookedComputers(){
return bookedComputers;
}

public void setLabDate(Date labDate){
    this.labDate = new Date(labDate); 
}

public Date getLabDate(){
    return labDate;
}

//toString function 
public String toString(){
return String.format(" %-6d  %-10s  %-19s  %-19s %5d %18d %9s",getid(),labName,departmentName,sectionName,totalComputers,bookedComputers,(labDate != null ? labDate.toString() : "No Date"));

}


      }




