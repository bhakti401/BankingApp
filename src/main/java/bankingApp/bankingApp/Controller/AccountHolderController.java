package bankingApp.bankingApp.Controller;

import bankingApp.bankingApp.Repository.TransactionRepository;
import bankingApp.bankingApp.Service.AccountHolderService;
import bankingApp.bankingApp.Service.InsufficientBalanceException;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import javax.security.auth.login.AccountNotFoundException;

@RestController
@RequestMapping("/account")
public class AccountHolderController
{
    @Autowired
    private AccountHolderService accountHolderService;

    @PostMapping("/create")
    public JsonNode createAccount(@RequestBody JsonNode jsonNode){
        return accountHolderService.createAccount(jsonNode);
    }

    //getAllAccountHolder
    @GetMapping("/getAll")
    public JsonNode getAllAccountHolderData(){
        return accountHolderService.getAllAccountHolderData();

    }
    //getAccountHolderByAccountId
    @GetMapping("/{accountId}")
    public JsonNode getAccountHolderById(@PathVariable("accountId")Long accountId){
        return accountHolderService.getAccountHolderById(accountId);

    }

  //DeleteAccountHolder
    @DeleteMapping("/{accountId}")
    public JsonNode deleteAccountHolderByAccountId(@PathVariable("accountId") Long accountId){
        return accountHolderService.deleteAccountHolderByAccountId(accountId);
    }
    //Deposit--->money deposit in our bank account
    @GetMapping("/deposit/{accountId}")
    public JsonNode deposit(@PathVariable Long accountId,@RequestParam Double amount){
        try {
            return accountHolderService.deposit(accountId,amount);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //withdrawal

    }
    @GetMapping("/withdrawal/{accountId}")
    public JsonNode withdraw(@PathVariable Long accountId,@RequestParam Double amount) throws InsufficientBalanceException, AccountNotFoundException {
        return accountHolderService.withdraw(accountId,amount);
    }
    //download bank statement

    @GetMapping("/statement/{accountId}")
    public JsonNode getBankStatement(@PathVariable Long accountId) throws AccountNotFoundException {
        return accountHolderService. getBankStatement(accountId);
    }
//Download bank statement by data range-->fromDate to toDate

    @PostMapping("/statement/dateRange/{accountId}")
    public JsonNode getBankStatementByDateRange(@PathVariable Long accountId,@RequestBody JsonNode jsonNode) throws AccountNotFoundException {
        return accountHolderService.getBankStatementByDateRange(accountId,jsonNode);
    }


}
