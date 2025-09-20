package com.byoe;

import java.util.zip.CRC32;

public class AcornByoe1 {
public int BYOE(String ElmerID) {
	CRC32 cr= new CRC32();
	cr.update(ElmerID.getBytes());
	long enc=(long)cr.getValue();
	System.out.println("Verification Code is"+enc%100);
	long verificationcode= enc %100;
	return(int) verificationcode;
}
public static void main(String[] args) {
	AcornByoe1 a =new AcornByoe1();
	a.BYOE("9905");
}
}
