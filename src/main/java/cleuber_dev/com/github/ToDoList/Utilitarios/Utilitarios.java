package cleuber_dev.com.github.ToDoList.Utilitarios;

import java.beans.PropertyDescriptor;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;


public class Utilitarios {

    public static void copyNonNullProperties(Object source, Object target){
        BeanUtils.copyProperties(source, target, getNullPropertyNames(source));
    }

    public static String[] getNullPropertyNames(Object source){
        
        final BeanWrapper src = new BeanWrapperImpl(source);
        PropertyDescriptor[] pds = src.getPropertyDescriptors();
        Set<String> nomeVazio = new HashSet<>();

        for(PropertyDescriptor pd : pds){
            Object srcValor = src.getPropertyValue(pd.getName());
            if (srcValor == null) {
                nomeVazio.add(pd.getName());               
            }
        }

        String[] resultado = new String[nomeVazio.size()];
        return nomeVazio.toArray(resultado);

    }
    
}
