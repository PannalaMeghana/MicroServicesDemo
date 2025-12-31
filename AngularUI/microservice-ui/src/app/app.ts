import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { appService } from './services/appService';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,CommonModule,FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('microservice-ui');
   num1!: number;
  num2!: number;
  operator: string = '+';
  calcResult: any;

  // Interest inputs
  principal!: number;
  years!: number;
  interestResult: any;

  constructor(private appService: appService) {}

  callCalculator() {
    const request = {
      num1: this.num1,
      num2: this.num2,
      operator: this.operator
    };

    this.appService.calculate(request).subscribe({
      next: (res) => this.calcResult = res,
      error: (err) => console.error(err)
    });
  }

  callInterestService() {
    const request = {
      principal: this.principal,
      years: this.years
    };

    this.appService.calculateInterest(request).subscribe({
      next: (res) => this.interestResult = res,
      error: (err) => console.error(err)
    });
  }
  }