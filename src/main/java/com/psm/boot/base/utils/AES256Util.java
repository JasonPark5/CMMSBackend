package com.psm.boot.base.utils;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.EncoderException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.net.URLCodec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class AES256Util {
    @Value("${aes.iv}")
    private String iv;
    private static String ACTIVE_IV;
    @Value("${aes.iv}")
    public void setActiveIv(String iv){
    	AES256Util.ACTIVE_IV = iv;
    }
    @Value("${aes.sk}")
    private String secretKey;
    private static String ACTIVE_SK;
    @Value("${aes.sk}")
    public void setActiveSk(String sk){
    	AES256Util.ACTIVE_SK = sk;
    }
//    private Key keySpec;

    /**
     * 생성자 당분간 사용 X
     * 
     * @param key
     * @throws UnsupportedEncodingException
     */
//    public AES256Util(String baseKey) throws UnsupportedEncodingException {
//        int length = 16;
//        String key = baseKey;
//        if (key.length() <= length) {
//            key = Methods.leftPad(key, length, '0');
//        }
//        this.iv = key.substring(0, length);
//
//        byte[] keyBytes = new byte[length];
//        byte[] b = key.getBytes("UTF-8");
//        int len = b.length;
//        if (len > keyBytes.length) {
//            len = keyBytes.length;
//        }
//        System.arraycopy(b, 0, keyBytes, 0, len);
//        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
//
//        this.keySpec = keySpec;
//    }

    /**
     * AES256 바이너리 암호화
     * 
     * @param bytes
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public byte[] aesEncode(byte[] bytes) throws java.io.UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.ENCRYPT_MODE, 
        		new SecretKeySpec(ACTIVE_SK.getBytes(), "AES"), 
        		new IvParameterSpec(ACTIVE_IV.getBytes()));

        byte[] encrypted = c.doFinal(bytes);

        return encrypted;
    }

    /**
     * AES256 바이너리 복호화
     * 
     * @param bytes
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public byte[] aesDecode(byte[] bytes) throws java.io.UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.DECRYPT_MODE, 
        		new SecretKeySpec(ACTIVE_SK.getBytes(), "AES"),
        		new IvParameterSpec(ACTIVE_IV.getBytes("UTF-8")));

        byte[] decrypted = c.doFinal(bytes);

        return decrypted;
    }

    /**
     * AES256 암호화
     * 
     * @param str
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public String aesEncode(String str) throws java.io.UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.ENCRYPT_MODE, 
        		new SecretKeySpec(ACTIVE_SK.getBytes(), "AES"),
        		new IvParameterSpec(ACTIVE_IV.getBytes()));

        byte[] encrypted = c.doFinal(str.getBytes("UTF-8"));
        String enStr = new String(Base64.encodeBase64(encrypted));

        return enStr;
    }

    /**
     * AES256 복호화
     * 
     * @param str
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public String aesDecode(String str) throws java.io.UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, IllegalBlockSizeException, BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.DECRYPT_MODE, 
        		new SecretKeySpec(ACTIVE_SK.getBytes(), "AES"),
        		new IvParameterSpec(ACTIVE_IV.getBytes())); // "UTF-8"

        byte[] byteStr = Base64.decodeBase64(str.getBytes());

        return new String(c.doFinal(byteStr), "UTF-8");
    }

    /**
     * UrlEncoding + AES256 Encoding
     * 
     * @param str
     * @return
     * @throws NoSuchPaddingException
     * @throws InvalidAlgorithmParameterException
     * @throws UnsupportedEncodingException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     * @throws EncoderException
     */
    public String fullEncode(String str) throws NoSuchPaddingException, InvalidAlgorithmParameterException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException, InvalidKeyException, EncoderException {
        if (str == null || str.equals("")) {
            return str;
        }
        URLCodec urlCodec = new URLCodec();
        return urlCodec.encode(this.aesEncode(str));
    }

    /**
     * UrlEncoding + AES256 Decoding
     * 
     * @param str
     * @return
     * @throws DecoderException
     * @throws NoSuchPaddingException
     * @throws InvalidAlgorithmParameterException
     * @throws UnsupportedEncodingException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     */
    public String fullDecode(String str) throws DecoderException, NoSuchPaddingException, InvalidAlgorithmParameterException, UnsupportedEncodingException, IllegalBlockSizeException, BadPaddingException, NoSuchAlgorithmException, InvalidKeyException {

        if (str == null || str.equals("")) {
            return str;
        }
        URLCodec urlCodec = new URLCodec();
        return this.aesDecode(urlCodec.decode(str));
    }
}
