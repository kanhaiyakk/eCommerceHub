export interface AddressDTO {
  id?: number;
  street: string;
  city: string;
  state: string;
  country: string;
  zipCode: string;
}

export interface OrderItemDTO {
  id: number;
  productId: number;
  productName: string;
  quantity: number;
  price: number;
}

export interface OrderDTO {
  id: number;
  items: OrderItemDTO[];
  totalAmount: number;
  status: string;
  orderDate: string;
  shippingAddress: AddressDTO;
}
