package com.dksys.shem;

import java.security.NoSuchAlgorithmException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.dksys.shem.util.EncryptUtil;
import com.dksys.shem.web.cmon.service.RFCService;
import com.dksys.shem.web.cmon.vo.HrVO;

//@SpringBootTest
class SESApplicationTests
{

	private final Logger log = LogManager.getLogger(this.getClass());
	
	@Autowired
	private RFCService rFCService;
	
//	@Test
	void processRFC()
	{
		// 12110051
		String empNo = "12110051";
		HrVO result = rFCService.getHrInfo(empNo);
		log.info(result.toString());
	}
	
//	@Test
	void encryptSHA256()
	{
		String text = "1234"; 
		// B9C950640E1B3740E98ACB93E669C65766F6670DD1609BA91FF41052BA48C6F3
		try {
			String enc = EncryptUtil.getSHA256(text);
			log.debug("enc : {}", enc);
		} catch ( NoSuchAlgorithmException e ) {
			e.printStackTrace();
		}
	}

//	@Test
	void encodeDecodeBy3DES()
	{
		try {
			String text = "jaehyun.kim.ptn";
			// 767b160498d51d3b01083c2c7b1e19ca
			String encodeText = encode3DES(text);
			decode3DES(encodeText);
		} catch ( Exception e ) {
			e.printStackTrace();
		}
	}
	
//	@Test
	void decode3DES()
	{
		String desText = "33874cbebb3684e9b0c17cd7ede59d3a";
		try {
			decode3DES(desText);
		} catch ( Exception e ) {
			e.printStackTrace();
		}
	}
	
	String decode3DES(String encodedString) throws Exception
	{
		String decodedString = EncryptUtil.get3DESDecrypt(encodedString);
		
		log.debug("encodedString : {}", encodedString);
		log.debug("decodedString : {}", decodedString);
		
		return decodedString;
	}
	
	String encode3DES(String originalInput) throws Exception
	{
		String encodedString = EncryptUtil.get3DESEncrypt(originalInput);
		log.debug("originalInput : {}", originalInput);
		log.debug("encodedString : {}", encodedString);
		
		return encodedString;
	}
}
