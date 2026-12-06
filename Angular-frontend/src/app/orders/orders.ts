import { Component } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { inject } from '@angular/core';
import {AsyncPipe} from '@angular/common';
import {OrderListState, RequestStatus, Order} from '../model/orders.model';
import {catchError, map, Observable, of} from 'rxjs';
import {Loading} from '../services/loading';



@Component({
  imports: [AsyncPipe],
  selector: 'app-orders',
  styleUrl: './orders.css',
  templateUrl: './orders.html',
})
export class Orders {
  private http = inject(HttpClient);
  public loadService = inject(Loading);

  orders$:Observable<OrderListState>  = this.http.get<Order[]>
  ("http://localhost:8083/query/orders/all")
    .pipe(
      map(resp => {
        return {orders:resp, status:RequestStatus.SUCCESS}
      }),
      catchError((err, caught) => {
        return of({status : RequestStatus.ERROR, errorMessage : err.statusText})
      })
    );
  protected readonly RequestStatus = RequestStatus;

}
