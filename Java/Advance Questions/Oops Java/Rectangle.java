public class Rectangle{
    int length;
    int width;

    public void setData(int length , int width){
        this.length=length;
        this.width=width;
    }

    public void getData(){
        int area = length*width;
        System.out.print(area);
    }
    public static void main(String[] args){
        Rectangle rec=new Rectangle();
        rec.setData(2,4);
        System.out.print("The area of Rectangle: ");
        rec.getData();
    }
}