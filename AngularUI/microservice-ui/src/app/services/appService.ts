import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
@Injectable({
  providedIn: 'root',
})
export class appService {
  private calculatorUrl = 'http://localhost:8080/api/calculate';
  private interestUrl = 'http://localhost:8181/api/simple-interest';

  constructor(private http: HttpClient) {}

  calculate(data: any): Observable<any> {
    return this.http.post(this.calculatorUrl, data);
  }

  calculateInterest(data: any): Observable<any> {
    return this.http.post(this.interestUrl, data);
  }
}
