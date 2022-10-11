package com.dksys.shem.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import com.dksys.shem.util.tripleDES.TripleDESCrypt;

public class EncryptUtil
{
//	@Value("${enc.public-key:ssopublickey}")
//	private static String PUBLIC_KEY_3DES_SSO;
//	
//	@Value("${enc.charset:euc-kr}")
//	private static String EUC_KR_CHARSET;
	
	private static final String PUBLIC_KEY_3DES_SSO = "ssopublickey";
	private static String PUBLIC_KEY_3DES_DONGKUK_IRIS_2006 = "dongkuk iris 2006"; 
	
	private static final String EUC_KR_CHARSET = "euc-kr";
	
	public static String getSHA256(String text) throws NoSuchAlgorithmException
	{
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(text.getBytes());
        return bytesToHex(md.digest());
    }
    
    private static String bytesToHex(byte[] b)
    {
        char hexDigit[] = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
        StringBuffer buf = new StringBuffer();
        for ( int j = 0; j < b.length; j++)
        {
            buf.append(hexDigit[(b[j] >> 4) & 0x0f]);
            buf.append(hexDigit[b[j] & 0x0f]);
        }
        
        return buf.toString();
    }
    
	// 3DES 암호화
    public static String get3DESEncryptOldKey(String value) throws Exception
    {	
    	return get3DESEncrypt(PUBLIC_KEY_3DES_SSO, value, EUC_KR_CHARSET);
    }
    
    public static String get3DESEncrypt(String value) throws Exception
    {	
    	return get3DESEncrypt(PUBLIC_KEY_3DES_DONGKUK_IRIS_2006, value, EUC_KR_CHARSET);
    }
    
    private static String get3DESEncrypt(String key, String value, String charSet) throws Exception
    {
        TripleDESCrypt tdc = new TripleDESCrypt(key, charSet);// userId 암호화 처리
        return tdc.hexEncrypt(value, charSet);
    }
    
	// 3DES 복호화
    public static String get3DESDecryptOldKey(String value) throws Exception
    {
    	return get3DESDecrypt(PUBLIC_KEY_3DES_SSO, value, EUC_KR_CHARSET);
    }
        
    public static String get3DESDecrypt(String value) throws Exception
    {
    	return get3DESDecrypt(PUBLIC_KEY_3DES_DONGKUK_IRIS_2006, value, EUC_KR_CHARSET);
    }
    
    private static String get3DESDecrypt(String key, String value, String charSet) throws Exception
    {
        TripleDESCrypt tdc = new TripleDESCrypt(key, charSet);
        return tdc.hexDecrypt(value, charSet);
    }
}
