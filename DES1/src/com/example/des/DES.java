package com.example.des;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.swing.JOptionPane;

public class DES {
	byte[] skey=new byte[1000];
	String skeyString;
	static byte[] raw;
	String inputmessage,encrypteddata,decryptedMesssage;
	public DES() {
		try {
			generateSymmetricKey();
			inputmessage=JOptionPane.showInputDialog(null,"Enter Input Message:");
			byte[] ibyte=inputmessage.getBytes();
			byte[] ebyte=encrypt(raw,ibyte);
			String encrypteddata=new String(ebyte);
			System.out.println("Encrypted message is:"+encrypteddata);
			JOptionPane.showMessageDialog(null, "Encrypetd data is:"+encrypteddata);
			byte[] dbyte=decrypt(raw,ebyte);
			String decryptedmessage=new String(dbyte);
			System.out.println("Decrypted message is:"+decryptedmessage);
			JOptionPane.showMessageDialog(null, "Decrypetd data is:"+decryptedmessage);
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
	}
	void generateSymmetricKey() {
		try {
			Random r=new Random();
			int num=r.nextInt(1000);
			String knum=String.valueOf(num);
			byte[] knumb=knum.getBytes();
			skey=getRawKey(knumb);
			skeyString=new String(skey);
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
	private static byte[] encrypt(byte[] raw,byte[] clear) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		SecretKeySpec skeySpec=new SecretKeySpec(raw,"DES");
		Cipher cipher=Cipher.getInstance("DES");
		cipher.init(Cipher.ENCRYPT_MODE, skeySpec);
		byte[] encrypted=cipher.doFinal(clear);
		return encrypted;
		
		
	}
	private static byte[] decrypt(byte[] raw,byte[] encrypted) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
		SecretKeySpec skeySpec=new SecretKeySpec(raw,"DES");
		Cipher cipher=Cipher.getInstance("DES");
		cipher.init(Cipher.DECRYPT_MODE, skeySpec);
		byte[] decrypted=cipher.doFinal(encrypted);
		return decrypted;
	}

	public static void main(String[] args) {
	     DES d1=new DES();
		// TODO Auto-generated method stub

	}

}
