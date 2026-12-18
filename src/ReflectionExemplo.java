import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class ReflectionExemplo {
    private List<String> lista;

    public void executar() throws Exception{

        //1. INSTANCIAR ARRAYLIST USANDO REFLECTION
        Class<?> classe = Class.forName("java.util.ArrayList");

        Constructor<?> construtor = classe.getConstructor();
        lista = (List<String>) construtor.newInstance();

        //2.LOCALIZAR METODO ADD
        Method metodoAdd = classe.getMethod("add", Object.class);

        //3.ADICIONAR VALORES USANDO REFLECTION
        metodoAdd.invoke(lista, "João");
        metodoAdd.invoke(lista, "Maria");
        metodoAdd.invoke(lista, "Pedro");
        metodoAdd.invoke(lista, "Rodrigues");

        //4.LOCALIZAR O METODO ITERATOR
        Method metodoIterator = classe.getMethod("iterator");

        //5.OBTER O ITERATOR USANDO REFLECTION
        Object iterator = metodoIterator.invoke(lista);

        Class<?> classeIterator = iterator.getClass().getInterfaces()[0];

        Method metodoHasNext = classeIterator.getMethod("hasNext");
        Method metodoNext = classeIterator.getMethod("next");

        //6.PERCORRER E EXIBIR OS VALORES USANDO REFLECTION
        while ((boolean) metodoHasNext.invoke(iterator)) {

            Object valor = metodoNext.invoke(iterator);

            System.out.println(valor);
        }

    }
    public static void main(String[] args) throws Exception{
        ReflectionExemplo exemplo = new ReflectionExemplo();
        exemplo.executar();
    }
}
