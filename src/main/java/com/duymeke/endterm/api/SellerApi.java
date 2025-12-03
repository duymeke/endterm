package com.duymeke.endterm.api;



import com.duymeke.endterm.dto.SellerDto;
import com.duymeke.endterm.services.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sellers")
public class SellerApi {

    @Autowired
    private SellerService sellerService;

    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        return new ResponseEntity<>(sellerService.getAllSellers(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        return new ResponseEntity<>(sellerService.getSellerById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody SellerDto sellerDto) {
        return new ResponseEntity<>(sellerService.createSeller(sellerDto), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable Long id, @RequestBody SellerDto sellerDto) {
        return new ResponseEntity<>(sellerService.updateSeller(id, sellerDto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        sellerService.deleteSeller(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
