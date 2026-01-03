package ma.importprocess.delegates;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Component;

@Component
public class BadrDelegate implements JavaDelegate {

    @Override
    public void execute(DelegateExecution execution) {
        System.out.println("BADR: Imputation de l’Engagement d’Importation");
        execution.setVariable("imputed", true);
    }
}
