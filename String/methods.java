import java.util.Scanner;
class Sequence{
    private String data;

    public Sequence(String data){
        this.data =  data ;
    }

    public String getUpperCase(){
        char arr[]= data.toCharArray();
        String result = "";
        for (char element : arr ){
            if(element >= 'a' && element <= 'z')
            element = element - 32; 
            result = result +element;
        }
        return result;
    }
}