import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { CartService } from '../../services/cart.service';
import { CartDTO } from '../../models/cart.models';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-cart',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './cart.component.html',
  styleUrl: './cart.component.css'
})
export class CartComponent implements OnInit {
  cart?: CartDTO;

  constructor(private cartService: CartService) { }

  ngOnInit(): void {
    this.loadCart();
  }

  loadCart(): void {
    this.cartService.getCart().subscribe({
      next: data => {
        this.cart = data;
      },
      error: err => {
        console.error(err);
      }
    });
  }

  removeItem(id: number): void {
    this.cartService.removeFromCart(id).subscribe({
      next: () => {
        this.loadCart();
      },
      error: err => {
        console.error(err);
      }
    });
  }

  updateQuantity(id: number, quantity: number): void {
    if (quantity < 1) return;
    this.cartService.updateCartItem(id, quantity).subscribe({
      next: () => {
        this.loadCart();
      },
      error: err => {
        console.error(err);
      }
    });
  }
}
