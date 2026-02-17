package Generic;
class Util<T>{
    private T data;

    public void setData(T data){
        this.data=data;
    }
    public T getData() {
        return data;
    }
}
public class GenericDay1 {
    public static void main(String[] args) {
        Util<String> util = new Util<>();
        util.setData("Hello");
        System.out.println(util.getData());
    }
}
