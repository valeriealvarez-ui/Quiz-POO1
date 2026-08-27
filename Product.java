public class Product {
    //Atributos privados
    private String name;
    private  double price;
    private String code;

    public Product(String name, Double price, String code){
        this.name = name;
        this.price = price;
        this.code = code;
    }

    //Getters 
    public String getName (){
        return name;
    }
   

    // public void getPrice(double price){
    //    return price;
    // }

    //     public String getCode(){
    //         return code;
    //     }

        Overridepublic stringtoString(){
            return"Codigo"+ code+
            "Nombre: "+name+
            "Price: $"+ price;
        }
    }