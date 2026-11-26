package entities;

public class entities_retangulo {
    public double widht;
    public double height;

    public double area(){
        return widht * height;
    }

    public double perimeter(){
        return 2 * (widht + height);
    }
    public double diagonal(){
       double raiz = widht*widht+height*height;
       return Math.sqrt(raiz);

    }

}
