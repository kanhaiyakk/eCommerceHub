import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { AddressDTO } from '../models/order.models';

const ADDRESS_API = 'http://localhost:8080/api/addresses';

@Injectable({
  providedIn: 'root'
})
export class AddressService {
  constructor(private http: HttpClient) {}

  getUserAddresses(): Observable<AddressDTO[]> {
    return this.http.get<AddressDTO[]>(ADDRESS_API);
  }

  createAddress(address: AddressDTO): Observable<AddressDTO> {
    return this.http.post<AddressDTO>(ADDRESS_API, address);
  }
}
