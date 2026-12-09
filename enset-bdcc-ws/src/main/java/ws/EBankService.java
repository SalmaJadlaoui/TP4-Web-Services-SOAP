
package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.Date;
import java.util.List;

@WebService(serviceName = "EBank")
public class EBankService {

    @WebMethod(operationName = "ConvertEuroToDH")
    public double convert(@WebParam(name = "amount") double mt) {
        return mt * 11.4;
    }

    @WebMethod
    public BankAccount getAccount(@WebParam(name = "id") int accountId) {
        return new BankAccount(accountId, 1000 + Math.random() * 10000, new Date());
    }

    @WebMethod
    public List<BankAccount> accountList() {
        return List.of(
                new BankAccount(1, 1000 + Math.random() * 10000, new Date()),
                new BankAccount(2, 1000 + Math.random() * 10000, new Date()),
                new BankAccount(3, 1000 + Math.random() * 10000, new Date())
        );
    }
}
