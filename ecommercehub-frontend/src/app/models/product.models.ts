export interface ProductDTO {
  id: number;
  name: string;
  description: string;
  price: number;
  stockQuantity: number;
  active: boolean;
  imageUrl: string;
  categoryId: number;
  categoryName: string;
}

export interface ProductResponse {
  content: ProductDTO[];
  pageNo: number;
  pageSize: number;
  totalElements: number;
  totalPages: number;
  last: boolean;
}
