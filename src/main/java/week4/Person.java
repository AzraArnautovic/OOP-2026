package week4;

import java.util.ArrayList;

class person {
    private String name;
    private int age;

    public person(String initname){
        this.name = initname ;
        this.age = 0;
    }
    public person(String initname, int age){
        this.name = initname ;
        this.age = age;
    }

    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }

    public void setAge(int age){
        if (age>0)this.age=age;
                else this.age=-1;
    }
    public void setName(String name){
        this.name = name;
    }

    public void increaseAge(){
         this.age++;
    }

    public boolean isAdult(){
        return this.age >= 18;
    }

    public String toString(){
        return this.name + ", " + this.age;
    }

}
class Main{
public void main(String[] args) {
    person person1 = new person("Lala");
    person person2 = new person("Mala");
    person person3 = new person("Kiko", 18);

    /*System.out.println(person1.getName() + ", " + person2.getName());

    person1.increaseAge();

    System.out.println(person1.getAge() + ", " + person2.getAge());

    person1.increaseAge();

    System.out.println(person1.getAge() + ", " + person2.getAge());

    System.out.println(person1.isAdult() + ", " + person2.isAdult() + ", " + person3.isAdult());
    System.out.println(person1);
    System.out.println(person3);

    person1.setAge(-2);
    System.out.println(person1);*/
    ArrayList<person> lista = new ArrayList<>();

    Group g = new Group(lista);
    g.addPerson(person1);
    g.addPerson(person3);
    g.addPerson(person2);

    //g.listPeople();

    System.out.println(g);
    g.removePerson("Lala");
    System.out.println(g);
    g.removePerson("Kiko");
    System.out.println(g);


}
}

class Group{
    private ArrayList<person> list;


    public Group(ArrayList<person> list) {
        this.list = list;
    }

    public ArrayList<person> getList() {
        return list;
    }

    public void setList(ArrayList<person> list) {
        this.list = list;
    }

    public void addPerson(person person){
        this.list.add(person);
    }
    public void listPeople(){
        for (person p: list){
            System.out.println(p);
        }
    }

   public void removePerson(String name){
       int i = 0;
       while (i < list.size()){
           if (list.get(i).getName().equals(name)){
               list.remove(i);
           }else{
               i++;
           }
       }
    }
    @Override
    public String toString() {
        return "Group members: " + list;
    }
}
