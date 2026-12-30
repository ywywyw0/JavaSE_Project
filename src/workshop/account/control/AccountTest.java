package workshop.account.control;

import workshop.account.entity.Account;
import workshop.account.exception.InsufficientBalanceException;

public class AccountTest {
	public static void main(String[] args) {
		System.out.println("Account 객체 생성");
		try {
		Account account = new Account();
		account.setCustId("A1100");
		account.setAcctId("221-22-3477");
		account.deposit(100000);
		account.withdraw(1000);
		
		Account account2 = new Account("A2100", "221-22-4577", 10000);
		
		System.out.println("고객번호 = " + account.getCustId());
		System.out.println("계좌번호 = " + account.getAcctId());
		System.out.println("잔액 = " + account.getBalance());
		
		System.out.println("고객번호 = " + account2.getCustId());
		System.out.println("계좌번호 = " + account2.getAcctId());
		System.out.println("잔액 = " + account2.getBalance());
		System.out.println(account2.toString());
		System.out.println("20000원 출금 요청");

		account2.withdraw(20000);
		
		
		} catch (InsufficientBalanceException e) {
			System.err.println("Error 메세지" + e.getMessage() + " " + e.getCurrentBalance());
		}
		}
		
}
