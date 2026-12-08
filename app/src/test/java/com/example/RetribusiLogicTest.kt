package com.example

import com.example.data.model.JenisPeriode
import com.example.data.model.WargaTarif
import com.example.ui.viewmodel.RetribusiViewModel
import java.util.Calendar
import org.junit.Assert.assertEquals
import org.junit.Test

class RetribusiLogicTest {

  @Test
  fun `calculateTariff computes single month correctly`() {
    val result =
      RetribusiViewModel.calculateTariff(
        tarifPerBulan = 15000,
        jenisPeriode = JenisPeriode.SATU_BULAN,
        selectedBulanTunggal = "Maret",
        selectedTahunFull = "2026",
        startDateMillis = null,
        endDateMillis = null,
      )
    assertEquals(1, result.jumlahBulan)
    assertEquals(15000, result.totalBayar)
    assertEquals("Bulan Maret", result.infoPeriodeText)
  }

  @Test
  fun `calculateTariff computes full year correctly`() {
    val result =
      RetribusiViewModel.calculateTariff(
        tarifPerBulan = 10000,
        jenisPeriode = JenisPeriode.SATU_TAHUN,
        selectedBulanTunggal = null,
        selectedTahunFull = "2026",
        startDateMillis = null,
        endDateMillis = null,
      )
    assertEquals(12, result.jumlahBulan)
    assertEquals(120000, result.totalBayar)
    assertEquals("Tahun Penuh 2026", result.infoPeriodeText)
  }

  @Test
  fun `calculateTariff computes inclusive month range correctly`() {
    val start = Calendar.getInstance().apply { set(2026, Calendar.JANUARY, 15, 0, 0, 0) }.timeInMillis
    val end = Calendar.getInstance().apply { set(2026, Calendar.APRIL, 2, 0, 0, 0) }.timeInMillis

    val result =
      RetribusiViewModel.calculateTariff(
        tarifPerBulan = 20000,
        jenisPeriode = JenisPeriode.RENTANG,
        selectedBulanTunggal = null,
        selectedTahunFull = "2026",
        startDateMillis = start,
        endDateMillis = end,
      )
    assertEquals(4, result.jumlahBulan)
    assertEquals(80000, result.totalBayar)
  }

  @Test
  fun `calculateTariff returns zero when end date precedes start date`() {
    val start = Calendar.getInstance().apply { set(2026, Calendar.MAY, 15, 0, 0, 0) }.timeInMillis
    val end = Calendar.getInstance().apply { set(2026, Calendar.FEBRUARY, 2, 0, 0, 0) }.timeInMillis

    val result =
      RetribusiViewModel.calculateTariff(
        tarifPerBulan = 20000,
        jenisPeriode = JenisPeriode.RENTANG,
        selectedBulanTunggal = null,
        selectedTahunFull = "2026",
        startDateMillis = start,
        endDateMillis = end,
      )
    assertEquals(0, result.jumlahBulan)
    assertEquals(0, result.totalBayar)
    assertEquals("", result.infoPeriodeText)
  }

  @Test
  fun `wargaTarif formats non-listrik fallback properly`() {
    val withDaya = WargaTarif(tarif = 15000, kategori = "Rumah Tangga", daya = "900 VA")
    val withoutDaya = WargaTarif(tarif = 30000, kategori = "Niaga", daya = "")

    assertEquals("Rumah Tangga | 900 VA", withDaya.formattedKategoriDaya)
    assertEquals("Niaga | Non-Listrik", withoutDaya.formattedKategoriDaya)
  }
}
