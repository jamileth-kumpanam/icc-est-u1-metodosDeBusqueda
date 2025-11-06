package views;

public class ShowConsole {
    
    public ShowConsole(){
    }

    public void printArray(int[] num){
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]);
            if (i < num.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(); 
    }

    public void printResult(int position, int value){
        if(position == -1){
            System.out.println("Error -> No se encontro el {" + value + "}");
        } else {
            System.out.println("El numero {" + value + "} encontro en la posiscion [" + position + "]");
        }
    }

    public void printResult(Integer result, int value, boolean isObjectSearch){
        if(result == null){
            System.out.println("Error -> El numero buscado NO se encontro");
        } else {
            System.out.println("El {" + result + "} se encontro");
        }
    }
}