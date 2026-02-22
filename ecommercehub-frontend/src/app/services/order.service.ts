import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { OrderDTO } from '../models/order.models';

const ORDER_API = 'http://localhost:8080/api/orders';

@Injectable({
  providedIn: 'root'
})
export class OrderService {
  constructor(private http: HttpClient) {}

  placeOrder(addressId: number): Observable<OrderDTO> {
    return this.http.post<OrderDTO>(`${ORDER_API}/place?addressId=${addressId}`, {});
  }

  getUserOrders(): Observable<OrderDTO[]> {
    return this.http.get<OrderDTO[]>(`${ORDER_API}/user`);
  }
}
