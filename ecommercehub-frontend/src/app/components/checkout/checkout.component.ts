import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AddressService } from '../../services/address.service';
import { OrderService } from '../../services/order.service';
import { CartService } from '../../services/cart.service';
import { AddressDTO } from '../../models/order.models';
import { CartDTO } from '../../models/cart.models';
import { Router } from '@angular/router';

@Component({
  selector: 'app-checkout',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './checkout.component.html',
  styleUrl: './checkout.component.css'
})
export class CheckoutComponent implements OnInit {
  addresses: AddressDTO[] = [];
  selectedAddressId?: number;
  cart?: CartDTO;
  newAddress: AddressDTO = {
    street: '',
    city: '',
    state: '',
    country: '',
    zipCode: ''
  };
  showAddressForm = false;

  constructor(
    private addressService: AddressService,
    private orderService: OrderService,
    private cartService: CartService,
    private router: Router
  ) { }

  ngOnInit(): void {
    this.loadAddresses();
    this.loadCart();
  }

  loadAddresses(): void {
    this.addressService.getUserAddresses().subscribe({
      next: data => {
        this.addresses = data;
        if (data.length > 0) {
          this.selectedAddressId = data[0].id;
        } else {
          this.showAddressForm = true;
        }
      }
    });
  }

  loadCart(): void {
    this.cartService.getCart().subscribe(data => this.cart = data);
  }

  saveAddress(): void {
    this.addressService.createAddress(this.newAddress).subscribe({
      next: data => {
        this.addresses.push(data);
        this.selectedAddressId = data.id;
        this.showAddressForm = false;
      }
    });
  }

  placeOrder(): void {
    if (this.selectedAddressId) {
      this.orderService.placeOrder(this.selectedAddressId).subscribe({
        next: () => {
          alert('Order placed successfully!');
          this.router.navigate(['/profile']);
        },
        error: err => alert('Failed to place order: ' + err.error.message)
      });
    }
  }
}
