import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductService } from '../../services/product.service';
import { CartService } from '../../services/cart.service';
import { StorageService } from '../../services/storage.service';
import { ProductDTO } from '../../models/product.models';

@Component({
  selector: 'app-product-details',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product-details.component.html',
  styleUrl: './product-details.component.css'
})
export class ProductDetailsComponent implements OnInit {
  product?: ProductDTO;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private productService: ProductService,
    private cartService: CartService,
    private storageService: StorageService
  ) { }

  ngOnInit(): void {
    const id = Number(this.route.snapshot.paramMap.get('id'));
    if (id) {
      this.productService.getProductById(id).subscribe({
        next: data => {
          this.product = data;
        },
        error: err => {
          console.error(err);
        }
      });
    }
  }

  addToCart(): void {
    if (!this.storageService.isLoggedIn()) {
      this.router.navigate(['/login']);
      return;
    }

    if (this.product) {
      this.cartService.addToCart(this.product.id, 1).subscribe({
        next: () => {
          this.router.navigate(['/cart']);
        },
        error: err => {
          console.error(err);
        }
      });
    }
  }
}
