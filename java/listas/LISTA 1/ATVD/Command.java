import java.lang.annotation.*; //



@Retention(RetentionPolicy.RUNTIME)//mantem a notação disponivel em runtime 
@Target(ElementType.METHOD)//só pode ser usada em métodos
public @interface Command { //criando a annotation 
    String value(); 
}



