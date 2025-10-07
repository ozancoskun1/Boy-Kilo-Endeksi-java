package ScannerVeMathSinifi;

import java.util.Scanner;

public class Scannerr {
	public static void main(String[] args) {
		Scanner tara = new Scanner(
				System.in);/*
							 * 
							 * System.out.println("Lütfen yapmak istediğiniz işlemi seçiniz ");
							 * System.out.println("Boy kilo endeksi için lütfen 1'e basınız."); int
							 * kullaniciSecimi=tara.nextInt(); if(kullaniciSecimi==1) {
							 * 
							 * 
							 * System.out.println("************ BOY KİLO ENDEKSİ ************");
							 * System.out.println("");
							 * 
							 * System.out.println("Kilonuzu giriniz."); int kullaniciKilosu=tara.nextInt();
							 * System.out.println("Boyunuzu giriniz."); int kullaniciBoyu=tara.nextInt();
							 * if(kullaniciBoyu<=170&&kullaniciKilosu>=90) {
							 * System.out.println("Şişkosunuz."); } else
							 * if(kullaniciBoyu<=180&&kullaniciKilosu<=90) {
							 * System.out.println("Biraz Şişkosunuz"); } else {
							 * System.out.println("Normalsin"); System.out.println("İsminizi Girin"); String
							 * isim=tara.next(); System.out.println("Girilen İsim : " +isim);//tara.next
							 * sadece ilk kelimeyi alır. }
							 */

		System.out.println(
				"****************************  Boy-Kilo endeks Hesaplama Sistemine Hoşgeldiniz.  ******************");
		System.out.println("Lütfen isim-soyisim giriniz.");
		String isim = tara.nextLine();
		System.out.println("Sayın " + isim
				+ " lütfen önce boyunuzu 'cm 1,70örn' cinsinden daha sonra kilonuzu 'kg 70,5örn' cinsinden giriniz.");
		System.out.println("Boyunuzu Giriniz : ");
		double boy = tara.nextDouble();
		System.out.println("Kilonuzu Giriniz : ");
		double kilo = tara.nextDouble();

		double bki = kilo / (boy * boy);
		if (boy <= 0 && kilo <= 0) {
			System.out.println("HATALI GİRİŞ YAPTINIZ. BOY VE KİLO 0'DAN KÜÇÜK OLAMAZ.");
			return;
		}

		else if (bki < 18.5) {
			System.out.println("Kategori : Zayıf" + "-endeksiniz :" + bki);
		} else if (bki < 25) {
			System.out.println("Kategori : Normal Kilo" + "-endeksiniz :" + bki);
		}

		else if (bki < 30) {
			System.out.println("Kategori : Kilolu" + "-endeksiniz :" + bki);
		} else if (bki < 35) {
			System.out.println("Kategori : Fazla Kilolu" + "-endeksiniz :" + bki);
		} else if (bki < 40) {
			System.out.println("Kategori : Aşırı Kilolu" + "-endeksiniz :" + bki);
		} else {
			System.out.println("Yanlış ya da hatalı tuşlama yaptınız.Lütfen tekrar tuşlayınız.");
			return;
		}
		tara.close();

	}

}
