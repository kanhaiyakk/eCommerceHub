import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ProductDTO, ProductResponse } from '../models/product.models';

const PRODUCT_API = 'http://localhost:8080/api/products';
const FILE_API = 'http://localhost:8080/api/files';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  constructor(private http: HttpClient) {}

  uploadImage(file: File): Observable<any> {
    const formData: FormData = new FormData();
    formData.append('file', file);
    return this.http.post(`${FILE_API}/upload`, formData);
  }

  getAllProducts(params: any): Observable<ProductResponse> {
    let httpParams = new HttpParams();
    Object.keys(params).forEach(key => {
      if (params[key] !== null && params[key] !== undefined) {
        httpParams = httpParams.set(key, params[key]);
      }
    });
    return this.http.get<ProductResponse>(PRODUCT_API, { params: httpParams });
  }

  getProductById(id: number): Observable<ProductDTO> {
    return this.http.get<ProductDTO>(`${PRODUCT_API}/${id}`);
  }

  createProduct(product: ProductDTO): Observable<ProductDTO> {
    return this.http.post<ProductDTO>(PRODUCT_API, product);
  }

  updateProduct(id: number, product: ProductDTO): Observable<ProductDTO> {
    return this.http.put<ProductDTO>(`${PRODUCT_API}/${id}`, product);
  }

  deleteProduct(id: number): Observable<any> {
    return this.http.delete(`${PRODUCT_API}/${id}`);
  }
}
