import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { CartDTO } from '../models/cart.models';

const CART_API = 'http://localhost:8080/api/cart';

@Injectable({
  providedIn: 'root'
})
export class CartService {
  constructor(private http: HttpClient) {}

  getCart(): Observable<CartDTO> {
    return this.http.get<CartDTO>(CART_API);
  }

  addToCart(productId: number, quantity: number): Observable<CartDTO> {
    return this.http.post<CartDTO>(`${CART_API}/add/${productId}?quantity=${quantity}`, {});
  }

  updateCartItem(cartItemId: number, quantity: number): Observable<CartDTO> {
    return this.http.put<CartDTO>(`${CART_API}/update/${cartItemId}?quantity=${quantity}`, {});
  }

  removeFromCart(cartItemId: number): Observable<any> {
    return this.http.delete(`${CART_API}/remove/${cartItemId}`, { responseType: 'text' });
  }
}
