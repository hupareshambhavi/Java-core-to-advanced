package com.example;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.swing.JOptionPane;

public class DES1 {
	byte[] skey=new byte[1000];
	static byte[] raw;
	String inputmessage,encrypteddata,decrypteddata;
	String skeyString;
	public DES1() {
		try {
			generateSymmetricKey();
			inputmessage=JOptionPane.showInputDialog("Enter msg to encrypt");
			byte[] ibyte=inputmessage.getBytes();
			byte[] ebyte=encrypt(raw,ibyte);
			String encryptedata=new String(ebyte);
			System.out.println("Encrypted data is:"+encrypteddata);
			JOptionPane.showMessageDialog(null, "Encrypted data is:"+encryptedata);
			byte[] dbyte=decrypt(raw,ebyte);
			String decryptedata=new String(dbyte);
			System.out.println("Decrypted data is:"+decrypteddata);
			JOptionPane.showMessageDialog(null, "Decrypted data is:"+decryptedata);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	void generateSymmetricKey() {
		try {
			Random r=new Random;
			int num=r.nextInt(1000);
			String knum=String.valueOf(num);
			byte[] knumb=knum.getBytes();
			String skey=getRawkey(knumb);
			String skeyString=new String(skey);
			System.out.println("Symmetric key is:"+skeyString);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}
	private static byte[] getRawKey(byte[] seed) throws NoSuchAlgorithmException {
		KeyGenerator kgen=KeyGenerator.getInstance("DES");
		SecureRandom sr=SecureRandom.getInstance("SHA1PRNG");
		sr.setSeed(seed);
		kgen.init(56,sr);
		SecretKey skey=kgen.generateKey();
		raw=skey.getEncoded();
		return raw;
		
	}
	private static byte[] encrypt()

}
