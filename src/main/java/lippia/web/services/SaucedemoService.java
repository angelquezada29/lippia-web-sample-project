package lippia.web.services;

import com.crowdar.core.PropertyManager;
import lippia.web.constants.SaucedemoConstants;

import static com.crowdar.core.actions.ActionManager.setInput;
import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class SaucedemoService {

    public static void navegarWeb(){
        navigateTo(PropertyManager.getProperty("web.base.url"));
    }

    public static void ingresarNombreDeUsuario(String text) {
        setInput(SaucedemoConstants.INPUT_USERNAME_XPATH, text);
    }

}
