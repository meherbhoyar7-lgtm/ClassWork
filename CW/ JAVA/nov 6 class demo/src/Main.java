class SampleDemo
{
    String name;
    int age;
    String gender;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
public class Main
{
    public static void main(String[] args)
    {
        SampleDemo ramu=new SampleDemo();
        ramu.setAge(19);
        ramu.setGender("female");
        ramu.setName("I love you Aachal !!, i will always till i take my last breathe , maybe we were not meant to be together in this universe but for sure in another universe ❤️");
        System.out.println("Name of person is:"+ramu.getName());
        System.out.println("Gender of person is:"+ramu.getGender());
        System.out.println("Age of person is:"+ramu.getAge());
    }
}
