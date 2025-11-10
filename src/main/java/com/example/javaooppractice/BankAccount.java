package com.example.javaooppractice;

import com.example.javaooppractice.exception.InsufficientFundsException;


/**
 * 银行账户类，支持存款和取款操作
 * 当余额不足时会抛出 异常
 */
public class BankAccount {

	private String accountNumber;
	private double balance;

	public BankAccount(String accountNumber,double initialBalance){
		this.accountNumber = accountNumber;
		this.balance = initialBalance >= 0 ? initialBalance : 0;
	}

	//存款方法
	public void deposit(double amount){
		if(amount<=0){
			throw new IllegalArgumentException("存款金额必须大于0");
		}
		balance += amount;
		System.out.println("账户" + accountNumber + "存款：" + amount + ", 余额：" + balance);
	}

	//取款方法
	public void withdraw(double amount) throws InsufficientFundsException {
		if(amount<=0){
			throw new IllegalArgumentException("取款金额必须大于0");
		}
		if(amount > balance){
			String message = String.format("取款失败：账户 %s 余额不足！请求金额: %.2f,当前余额: %.2f",
					accountNumber,amount,balance);
			throw new InsufficientFundsException(message);
		}

		balance -= amount;

		System.out.println("账户" + accountNumber + "取款：" + amount + ", 余额：" + balance);
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	@Override
	public String toString() {
		return "BankAccount{" +
				"账号='" + accountNumber + '\'' +
				", 余额=" + balance +
				'}';
	}
}
