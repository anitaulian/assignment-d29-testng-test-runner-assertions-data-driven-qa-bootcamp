package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomePageValidationTest {
    // === TUGAS A: Hard Assert (expected sengaja salah supaya test berhenti) ===
    @Test(description = "Hard Assert: cek title pada homepage LMS Dibimbing, kalau title gasesuai stop testing")
    public void hardAssertHomeTitle() {
        String actualTitle = "Dibimbing";   // placeholder 'judul yang terbaca'
        String expectedTitle = "Bimbingan"; // sengaja salah biar FAIL

        // Hard assert: jika tidak sama akan FAILED & baris setelah ini tidak dieksekusi
        Assert.assertEquals(actualTitle, expectedTitle, "Title homepage harus sesuai");

        // Baris berikut tidak akan jalan kalau assert di atas gagal
        System.out.println("harusnya ini gaakan muncul ya tulisan ini");
    }

    // === TUGAS B: Soft Assert (kumpulkan semua hasil, fail di akhir) ===
    @Test(description = "Soft Assert: cek beberapa elemen UI, minimal satu harus gagal")
    public void softAssertHomepageLMS() {
        SoftAssert softly = new SoftAssert();

        boolean logoVisible = true; // placeholder: logo terlihat (PASS)
        String actualTitle = "Bimbingan"; // placeholder: teks Title (sengaja dibikin salah - FAIL)
        int     sidebarMenuCount = 6; // placeholder: jumlah menu sidebar sesuai (PASS)

        // 1) Logo terlihat (PASS)
        softly.assertTrue(logoVisible, "Logo harus terlihat");

        // 2) Teks Title (FAIL sengaja salah)
        softly.assertEquals(actualTitle, "Dibimbing",
                "Teks title pada homepage harus 'Dibimbing'");

        // 3) Sidebar minimal 6 menu (PASS)
        softly.assertTrue(sidebarMenuCount >= 6,
                "Sidebar minimal 6 menu, actual: " + sidebarMenuCount);

        // WAJIB: laporkan semua hasil soft assert di akhir (kalau ada yang gagal, fail-nya di sini)
        softly.assertAll();
    }
}
