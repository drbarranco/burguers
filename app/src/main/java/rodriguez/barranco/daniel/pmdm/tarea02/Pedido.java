package rodriguez.barranco.daniel.pmdm.tarea02;

import android.widget.CheckBox;

import java.util.Locale;

public class Pedido {
        protected static String informeNombre;
        protected static String informeTelefono;
        protected static String informeEntrega;
        protected static String informeDireccion;
        protected static int cantidadSimple;
        protected static int cantidadCompleta;
        protected static int cantidadEspecial;
        protected static int cantidadCola;
        protected static int cantidadCerveza;
        protected static int cantidadNestea;
        protected static int cantidadFanta;
        protected static double precioSimple;
        protected static double precioCompleta;
        protected static double precioEspecial;
        protected static double precioCola;
        protected static double precioCerveza;
        protected static double precioNestea;
        protected static double precioFanta;
        protected static double totalSimple;
        protected static double totalCompleta;
        protected static double totalEspecial;
        protected static double totalCola;
        protected static double totalCerveza;
        protected static double totalNestea;
        protected static double totalFanta;
        protected static double iva;
        protected static double subtotal;
        protected static double total;
        protected static boolean veganoSimple;
        protected static boolean veganoCompleta;
        protected static boolean veganoEspecial;

    public Pedido() {

        totalSimple=cantidadSimple * precioSimple;
        totalCompleta=cantidadCompleta * precioCompleta;
        totalEspecial=cantidadEspecial * precioEspecial;
        totalCola=cantidadCola * precioCola;
        totalCerveza=cantidadCerveza * precioCerveza;
        totalNestea=cantidadNestea * precioNestea;
        totalFanta=cantidadFanta * precioFanta;
        subtotal=(totalCerveza+totalSimple+totalCola+totalCompleta+totalFanta+totalEspecial+totalNestea);
        iva=subtotal * 0.07;
        total=subtotal+iva;
    }


    @Override
    public String toString() {
        boolean esp = Locale.getDefault().getLanguage().equals("es");
        boolean domicilio= informeEntrega.equals("A domicilio")|informeEntrega.equals("At home");

        return  String.format("%s%s\n%s%s\n%s%s\n%s%s%s\n",esp?"Nombre del Cliente: ":"Customer Name: ",informeNombre,esp?"Teléfono: ":"Phone Number: ",
                informeTelefono,esp?"Modo de entrega: ":"Delivery Mode: ",informeEntrega,(domicilio && esp?"Domicilio: ":""),(domicilio && !esp?"Address: ":""),
                (domicilio?informeDireccion:""))+"---------------------------------------------------------------------\n"+
                (cantidadSimple>0? String.format("%s%11d%16.2f%14.2f%11s\n",(esp?"Hamburguesa Simple":"Simple Burguer           ")
                ,cantidadSimple,precioSimple,totalSimple,(veganoSimple?esp?"Vegano":"Vegan":"")):"") +
                (cantidadCompleta>0? String.format("%s%6d%16.2f%14.2f%11s\n",(esp?"Hamburguesa Completa":"Complet Burguer             ")
                        ,cantidadCompleta,precioCompleta,totalCompleta,(veganoCompleta?esp?"Vegano":"Vegan":"")):"") +
                (cantidadEspecial>0?String.format("%s%8d%16.2f%14.2f%11s\n",(esp?"Hamburguesa Especial":"Special Burguer             ")
                        ,cantidadEspecial,precioEspecial,totalEspecial,(veganoEspecial?esp?"Vegano":"Vegan":"")):"") +
                (cantidadCola>0? String.format("%s%32d%16.2f%14.2f\n",(esp?"Coca Cola":"Coke         "),cantidadCola,precioCola,totalCola):"") +
                (cantidadCerveza>0? String.format("%s%36d%12s%.2f%10s%.2f\n",(esp?"Cerveza":"Beer      "),cantidadCerveza," ",precioCerveza," ",totalCerveza):"") +
                (cantidadFanta>0? String.format("%s%25d%12s%.2f%10s%.2f\n",(esp?"Fanta Naranja":"Fanta Orange "),cantidadFanta," ",precioFanta," ",totalFanta):"") +
                (cantidadNestea>0?String.format("%s%38d%12s%.2f%10s%.2f\n","Nestea",cantidadNestea," ",precioNestea," ",totalNestea):"")+
                "---------------------------------------------------------------------\n"+
                String.format("Subtotal%72.2f\n",subtotal)+
                String.format("IVA 7%s%75.2f\n","%",iva)+
                "---------------------------------------------------------------------\n"+
                String.format("Total%78.2f%s",total," €");
    }

}
