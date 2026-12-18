package com.angga.produk.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.angga.produk.entity.Produk;
import com.angga.produk.repository.ProdukRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProdukService {
  @Autowired
  private ProdukRepository produkRepository;

  public Produk getProdukById(Long id) {
    log.info("Mencari produk dengan ID: {}", id);
    return produkRepository.findById(id).orElse(null);
  }

  public List<Produk> getAllProduk() {
    log.info("Mengambil semua produk....");
    return produkRepository.findAll();
  }

  public Produk saveProduk(Produk produk) {
    log.info("Menyimpan produk: {}", produk);
    return produkRepository.save(produk);
  }

  public void deleteProduk(Long id) {
    log.info("Menghapus produk dengan ID: {}", id);
    produkRepository.deleteById(id);
  }

  public Produk updateProduk(Long id, Produk produk) {
    log.info("Memperbarui produk dengan ID: {}, data: {}", id, produk);
    Produk existingProduk = produkRepository.findById(id).orElse(null);
    if (existingProduk != null) {
      existingProduk.setNama(produk.getNama());
      existingProduk.setHarga(produk.getHarga());
      existingProduk.setDeskripsi(produk.getDeskripsi());
      existingProduk.setIdJenis(produk.getIdJenis());
      return produkRepository.save(existingProduk);
    }
    return null;
  }

  public List<Produk> getAllBarangByIdJenis(Long idjenis) {
    log.info("Mengambil semua produk dengan ID Jenis: {}", idjenis);
    return produkRepository.getAllBarangByIdJenis(idjenis);
  }

}
