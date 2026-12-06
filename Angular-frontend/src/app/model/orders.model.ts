export interface Order{
  orderDate? :string,
  deliveryDate? : number,
  deliveryAddress?:string,
  status? : string,
  name?:string
  email?:string
  tel?:string
}

export enum RequestStatus{
  SUCCESS = 0 , ERROR = 1
}

export interface OrderListState {
  orders? : Order[],
  status? : RequestStatus,
  errorMessage? : string
}
