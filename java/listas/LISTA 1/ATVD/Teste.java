public class Teste
{
	public static void main(String[] args) {
        testar("Calculator");
        testar("Banana");
	
	}
    static void testar(String nome){
        try{
            Class<?> classe = Class.forName(nome);
            Object objeto = classe.getDeclaredConstructor().newInstance();
            objeto.getClass().getName();
            System.out.println("Criado: " + objeto.getClass().getName());
        }catch (ClassNotFoundException e) {
            System.out.println("Erro: classe não encontrada " + e);

        } catch ( Exception e) {
            System.out.println("erro ao instanciar " + e);
        }

    }



}
