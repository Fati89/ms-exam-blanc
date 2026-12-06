export interface Client {
  id?: string;
  name?: string;
  email?: string;
  tel?: string;
}

export interface Order {
  id?: string;
  customerId?: string;
  orderDate?: string;
  deliveryDate?: string;
  deliveryAddress?: string;
  status?: string;
  client?: Client;
}

export enum RequestStatus{
  SUCCESS = 0 , ERROR = 1
}

export interface OrderListState {
  orders? : Order[],
  status? : RequestStatus,
  errorMessage? : string
}
