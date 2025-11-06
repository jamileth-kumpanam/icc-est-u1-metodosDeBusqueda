package controllers;

import views.ShowConsole;

public class MetodosBusqueda {
    
    private int[] arreglo;
    private ShowConsole showConsole;

    public MetodosBusqueda(){
        this.arreglo = new int[] {10, 11, -2, 5, 6, 8, 15, 22};
        this.showConsole = new ShowConsole();
        showConsole.printArray(arreglo);

        //Buscar el 5
        int result1 = busquedaLineal(arreglo, 5);
        showConsole.printResult(result1, 5);

        //Buscar el -2
        int result2 = busquedaLineal(arreglo, -2);
        showConsole.printResult(result2, -2);

        //Buscar el 20
        int result3 = busquedaLineal(arreglo, 20);
        showConsole.printResult(result3, 20);

        //Buscar el 10
        //value en printResult
        Integer result4 = busquedaLinealObj(100);
        showConsole.printResult(result4, 100);

    }

    //retorna la posicion del valor buscado, si no lo encuentra retorna -1
    public int busquedaLineal(int[] arreglo, int value){
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == value) {
                return i;
            }
        }
        return -1;
    }

    public int busquedaLinealWhile(int value){
        int i = 0;
        while (i < arreglo.length) {
            if (arreglo[i] == value) {
                return i;
            }
            i++;
        }
        return -1;
    }

    //retorna el OBJETO buscado si lo encontro
    //Si no lo encontro retorna null
    public Integer busquedaLinealObj(int value){
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == value) {
                return arreglo[i];
            }
        }
        return null;
    }
}
