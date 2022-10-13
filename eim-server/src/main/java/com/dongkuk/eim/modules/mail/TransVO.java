package com.dongkuk.eim.modules.mail;

import java.util.Map;

public class TransVO
{
	private String notiNo;
	private String notiTypeCd;
	private String sendUserId;
	private String recvUserId;
	private String sendCntc;
	private String recvCntc;
	private String title;
	private String content;
	private String rsltCd;
	private String rsltMsg;
	
	public TransVO() {}
	
	public TransVO(Map<String, String> vo)
	{
		this.setNotiNo    (String.valueOf(vo.get("notiNo")));
		this.setRecvUserId(vo.get("trgtUserId"));
		this.setRecvCntc  (vo.get("trgtCntc"));
		this.setTitle     (vo.get("notiTitl"));
		this.setContent   (vo.get("notiCntn"));
		this.setRsltCd    ("00");
	}

	public String getNotiNo() {
		return notiNo;
	}

	public void setNotiNo(String notiNo) {
		this.notiNo = notiNo;
	}

	public String getNotiTypeCd() {
		return notiTypeCd;
	}

	public void setNotiTypeCd(String notiTypeCd) {
		this.notiTypeCd = notiTypeCd;
	}

	public String getSendUserId() {
		return sendUserId;
	}

	public void setSendUserId(String sendUserId) {
		this.sendUserId = sendUserId;
	}

	public String getRecvUserId() {
		return recvUserId;
	}

	public void setRecvUserId(String recvUserId) {
		this.recvUserId = recvUserId;
	}

	public String getSendCntc() {
		return sendCntc;
	}

	public void setSendCntc(String sendCntc) {
		this.sendCntc = sendCntc;
	}

	public String getRecvCntc() {
		return recvCntc;
	}

	public void setRecvCntc(String recvCntc) {
		this.recvCntc = recvCntc;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getRsltCd() {
		return rsltCd;
	}

	public void setRsltCd(String rsltCd) {
		this.rsltCd = rsltCd;
	}

	public String getRsltMsg() {
		return rsltMsg;
	}

	public void setRsltMsg(String rsltMsg) {
		this.rsltMsg = rsltMsg;
	}
	
	
}
