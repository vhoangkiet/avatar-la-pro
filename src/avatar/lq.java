package avatar;

import javax.microedition.lcdui.Image;

import javax.microedition.lcdui.Graphics;
import vn.lapro.GameMidlet;

public final class lq {
   private int V = 1;
   public byte t = (byte)a(25217, 784710186849330917L);
   public m6 s;
   final ta[] r;
   final ta[] z;
   private final ta[] y;
   private int j = 0;
   int o = a(5941, 873624013694636892L);
   private int h = a(7622, 155428016604912046L);
   int q = 0;
   int B = -1;
   int A = -1;
   private int v;
   boolean K = false;
   boolean J = false;
   boolean H = false;
   private boolean C = false;
   private final ta[] Z;
   private final ta S;
   private final ta N;
   private final ta e;
   public static int[] Q;
   private int O = 0;
   private int W = 0;
   private int u = 0;
   private static long[] a;
   private static Integer[] b;

   public lq() {
      this.t = (byte)(7 + tn.W(4));
      this.Z = new ta[2];

      for(int var1 = 0; var1 < 2; ++var1) {
         this.Z[var1] = new ta(-10, 0, var1 * 15);
      }

      this.y = new ta[2];
      this.y[0] = new ta();
      this.y[1] = new ta();
      this.r = new ta[this.t];
      this.z = new ta[this.t];

      for(int var2 = 0; var2 < this.t; ++var2) {
         this.r[var2] = new ta();
         this.z[var2] = new ta();
      }

      this.S = new ta(0, 0, -1);
      this.N = new ta(0, 0, -1);
      this.e = new ta();
   }

   public final void x() {
      this.j = 0;
      this.q = 0;
      this.h = -(10 + tn.W(4));
      this.B = -1;
      this.K = false;
      this.J = false;
      this.C = false;
   }

   public final void A(m6 var1) {
      this.s = var1;
      if (var1.r == 0) {
         this.V = 1;
      } else {
         this.V = -1;
      }

      this.x();
      this.B = 0;
      this.A = 0;
      wy var2;
      if ((var2 = k9.I(var1.kS, 70)).Y >= 0) {
         var2 = (wy)k9.J(var2.Y);
      }

      kt var3 = k9.E[var2.d[3]];
      kt var4 = k9.E[var2.d[14]];
      int var5 = var1.H;
      int var6 = var1.G + var1.k0;
      this.y[0].e = var5 + var2.t[3] * _9.j + var3.p * _9.j;
      this.y[0].X = var6 + var2.y[3] * _9.j - 5 * (_9.j - 1);
      this.y[1].e = var5 + var2.t[14] * _9.j + var4.p * _9.j;
      this.y[1].X = var6 + var2.y[14] * _9.j - 5 * (_9.j - 1);
      this.S.A = -1;
      if (var1.Y == GameMidlet.a_m6.Y) {
         d9.d9_P();
         d9.x((byte)13);
      }

   }

   public final void e() {
      ++this.j;
      this.o = a(32382, 6787709785141836315L);

      for(int var1 = 0; var1 < this.t; ++var1) {
         this.r[var1].e = this.y[1].e;
         this.r[var1].X = this.y[1].X;
      }

   }

   public final void M(int var1) {
      this.r[0].e = this.y[var1].e;
      this.r[0].X = this.y[var1].X;
      if (var1 == 1) {
         this.s.w = (byte)a(27936, 7684164620179794250L);
      } else {
         this.s.w = (byte)a(613, 4419939039155226123L);
      }
   }

   public final void y() {
      boolean var1 = _j.R();
      if (this.s != null) {
         ++this.u;
         if (this.u >= 6) {
            this.u = 0;
         }

         int var10;
         ta var24;
         ta[] var24arr;
         int var25 = 0;
         int var45 = 0;
         ta[] var10002 = null;
         label610: {
            label603: {
               int var12;
               label602: {
                  int var46;
                  byte var48;
                  label611: {
                     label638: {
                        ta var10001;
                        if (this.j == 0) {
                           if (this.B != -1) {
                              ++this.B;
                              if (vo.v % 4 == 2) {
                                 label347: {
                                    if (this.s.w == 2) {
                                       this.s.w = (byte)a(21263, 674524235756525416L);
                                       if (this.B <= 16) {
                                          break label347;
                                       }

                                       this.e();
                                       this.B = -1;
                                       if (!var1) {
                                          break label347;
                                       }
                                    }

                                    this.s.w = (byte)a(27022, 857121222636989933L);
                                 }
                              }
                           }

                           if (this.K) {
                              if (this.o > 4 && vo.v % 6 == 3) {
                                 --this.o;
                              }

                              if (!this.J && vo.v % 6 == 3 && this.s != GameMidlet.a_m6) {
                                 label384: {
                                    if (this.s.w == 2) {
                                       this.M(1);
                                       if (!var1) {
                                          break label384;
                                       }
                                    }

                                    this.M(0);
                                 }
                              }

                              if (this.J && this.o <= 4) {
                                 this.o = a(27022, 857121222636989933L);
                                 var10 = 0;
                                 if (!this.C) {
                                    var12 = 0;

                                    while(var12 < this.t - 1) {
                                       var24arr = this.r;
                                       var46 = var12;
                                       var48 = 1;
                                       if (var1) {
                                          break label611;
                                       }

                                       if (tn.h(var24arr[var12 + 1].e - this.r[var12].e) > 1) {
                                          ++var10;
                                       }

                                       ++var12;
                                       if (var1) {
                                          break;
                                       }
                                    }
                                 }

                                 if (var10 == 0 && !this.C) {
                                    this.S.A = a(30723, 3468084544961018977L);
                                    this.C = true;
                                 }
                              }
                           }

                           if (this.H && (this.s.w == 2 || this.s.w == 13)) {
                              this.A(this.s);
                              this.H = false;
                           }

                           if (this.q != 0) {
                              var10 = 0;

                              while(var10 < 2) {
                                 var24 = this.Z[var10];
                                 if (var1) {
                                    break label610;
                                 }

                                 if (var24.A == 0 || this.Z[var10].e == -10) {
                                    this.Z[var10].e = this.z[this.t - 2].e;
                                    this.Z[var10].X = this.z[this.t - 2].X;
                                 }

                                 label471: {
                                    if (this.K) {
                                       var24 = this.Z[var10];
                                       var24.A += 2;
                                       if (!var1) {
                                          break label471;
                                       }
                                    }

                                    ++this.Z[var10].A;
                                 }

                                 int var39 = this.Z[var10].A;
                                 this.getClass();
                                 if (var39 > 25 + (this.K ? 10 : 0)) {
                                    this.Z[var10].A = 0;
                                 }

                                 ++var10;
                                 if (var1) {
                                    break;
                                 }
                              }
                           }

                           if (this.J) {
                              label506: {
                                 if (this.s.r == 0) {
                                    this.V = 1;
                                    if (!var1) {
                                       break label506;
                                    }
                                 }

                                 this.V = -1;
                              }

                              var10 = 0;
                              if (var10 >= this.t) {
                                 return;
                              }

                              var24 = this.r[var10];
                              break label610;
                           }

                           if (this.q != 1) {
                              break label603;
                           }

                           if (this.S.A != -1) {
                              break label638;
                           }

                           this.S.e = this.N.e = this.e.e = this.r[this.t - 1].e;
                           var24 = this.S;
                           var10001 = this.N;
                        } else {
                           label634: {
                              if (this.q == 1) {
                                 var10 = 1;

                                 label195: {
                                    while(var10 < this.t - 2) {
                                       if (var1) {
                                          break label195;
                                       }

                                       var24 = this.r[var10];
                                       var24.X += 6;
                                       ++var10;
                                       if (var1) {
                                          break;
                                       }
                                    }

                                 }

                                 if (this.C) {
                                    if (this.A <= 0) {
                                       this.W = tn.W(20);
                                    } else {
                                       label635: {
                                          ++this.O;
                                          if (this.O < 2) {
                                             var10 = 1;

                                             do {
                                                if (var10 >= this.t) {
                                                   break label635;
                                                }

                                                var24 = this.r[var10];
                                                var10001 = var24;
                                                if (var1) {
                                                   break label634;
                                                }

                                                var24.e -= 6;
                                                ++var10;
                                             } while(!var1);
                                          }

                                          if (this.O > 4 && this.O < 8) {
                                             var10 = 1;

                                             do {
                                                if (var10 >= this.t) {
                                                   break label635;
                                                }

                                                var24arr = this.r;
                                                if (var1) {
                                                   var24 = var24arr[var10];
                                                   break label610;
                                                }

                                                var24arr[var10].e += 6;
                                                ++var10;
                                             } while(!var1);
                                          }

                                          if (this.O > 14) {
                                             --this.W;
                                             if (this.W < 0) {
                                                this.O = 0;
                                                this.W = tn.W(20);
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    this.W = tn.W(20);
                                 }

                                 if (this.o == 10) {
                                    this.o = a(4822, 1976627996383418038L);
                                 }
                              }

                              var10 = 0;
                              var12 = this.t - 1;
                              byte var4 = 1;
                              if (this.J) {
                                 var4 = 0;
                              }

                              int var5 = 1;

                              label568: {
                                 int var10003;
                                 byte var10004;
                                 while(true) {
                                    if (var5 < this.t - this.q * var4) {
                                       var25 = this.r[var5].e;
                                       var45 = this.r[var5].X;
                                       var10002 = this.r;
                                       var10003 = var5;
                                       var10004 = 1;
                                       if (var1) {
                                          break;
                                       }

                                       int var6;
                                       if ((var6 = tn.W(var25, var45, var10002[var5 - 1].e, this.r[var5 - 1].X)) > this.o + 1) {
                                          var10 = 1;
                                          int var7 = var6 - this.o;
                                          var6 = tn.q(this.r[var5 - 1].e - this.r[var5].e, -(this.r[var5 - 1].X - this.r[var5].X));
                                          int var8 = var7 * tn.L(tn.G(var6)) >> 10;
                                          var6 = -(var7 * tn.V(tn.G(var6))) >> 10;
                                          var24 = this.r[var5];
                                          var24.e += var8;
                                          var24 = this.r[var5];
                                          var24.X += var6;
                                       }

                                       ++var5;
                                       if (!var1) {
                                          continue;
                                       }
                                    }

                                    if (this.r[var12].X < this.s.G + this.s.k0 + 5) {
                                       var24 = this.r[var12];
                                       var24.e += 10;
                                       this.r[var12].X += this.h;
                                       ++this.h;
                                    }

                                    if (this.J) {
                                       break label568;
                                    }

                                    var5 = var12 - 1;
                                    if (var5 <= 0) {
                                       break label568;
                                    }

                                    var24arr = this.r;
                                    if (var1) {
                                       var24 = var24arr[var5];
                                       break label610;
                                    }

                                    var25 = var24arr[var5].e;
                                    var45 = this.r[var5].X;
                                    var10002 = this.r;
                                    var10003 = var5;
                                    var10004 = 1;
                                    break;
                                 }

                                 while(true) {
                                    int var16;
                                    if ((var16 = tn.W(var25, var45, var10002[var10003 + var10004].e, this.r[var5 + 1].X)) > this.o + 1) {
                                       var10 = 1;
                                       int var19 = tn.q(this.r[var5 + 1].e - this.r[var5].e, -(this.r[var5 + 1].X - this.r[var5].X));
                                       int var17;
                                       int var20 = (var17 = var16 - this.o) * tn.L(tn.G(var19)) >> 10;
                                       var16 = -(var17 * tn.V(tn.G(var19))) >> 10;
                                       var24 = this.r[var5];
                                       var24.e += var20;
                                       var24 = this.r[var5];
                                       var24.X += var16;
                                    }

                                    --var5;
                                    if (var1 || var5 <= 0) {
                                       break;
                                    }

                                    var24arr = this.r;
                                    if (var1) {
                                       var24 = var24arr[var5];
                                       break label610;
                                    }

                                    var25 = var24arr[var5].e;
                                    var45 = this.r[var5].X;
                                    var10002 = this.r;
                                    var10003 = var5;
                                    var10004 = 1;
                                 }
                              }

                              if (var10 == 0) {
                                 this.q = 1;
                              }

                              if (this.B != -1) {
                                 ++this.B;
                                 if (vo.v % 4 == 2) {
                                    label184: {
                                       if (this.s.w == 2) {
                                          this.s.w = (byte)a(21263, 674524235756525416L);
                                          if (this.B <= 16) {
                                             break label184;
                                          }

                                          this.e();
                                          this.B = -1;
                                          if (!var1) {
                                             break label184;
                                          }
                                       }

                                       this.s.w = (byte)a(27022, 857121222636989933L);
                                    }
                                 }
                              }

                              if (this.K) {
                                 if (this.o > 4 && vo.v % 6 == 3) {
                                    --this.o;
                                 }

                                 if (!this.J && vo.v % 6 == 3 && this.s != GameMidlet.a_m6) {
                                    label174: {
                                       if (this.s.w == 2) {
                                          this.M(1);
                                          if (!var1) {
                                             break label174;
                                          }
                                       }

                                       this.M(0);
                                    }
                                 }

                                 if (this.J && this.o <= 4) {
                                    this.o = a(27022, 857121222636989933L);
                                    var10 = 0;
                                    if (!this.C) {
                                       var12 = 0;

                                       while(var12 < this.t - 1) {
                                          var24arr = this.r;
                                          var46 = var12;
                                          var48 = 1;
                                          if (var1) {
                                             break label611;
                                          }

                                          if (tn.h(var24arr[var12 + 1].e - this.r[var12].e) > 1) {
                                             ++var10;
                                          }

                                          ++var12;
                                          if (var1) {
                                             break;
                                          }
                                       }
                                    }

                                    if (var10 == 0 && !this.C) {
                                       this.S.A = a(30723, 3468084544961018977L);
                                       this.C = true;
                                    }
                                 }
                              }

                              if (this.H && (this.s.w == 2 || this.s.w == 13)) {
                                 this.A(this.s);
                                 this.H = false;
                              }

                              if (this.q != 0) {
                                 var10 = 0;

                                 while(var10 < 2) {
                                    var24 = this.Z[var10];
                                    if (var1) {
                                       break label610;
                                    }

                                    if (var24.A == 0 || this.Z[var10].e == -10) {
                                       this.Z[var10].e = this.z[this.t - 2].e;
                                       this.Z[var10].X = this.z[this.t - 2].X;
                                    }

                                    label284: {
                                       if (this.K) {
                                          var24 = this.Z[var10];
                                          var24.A += 2;
                                          if (!var1) {
                                             break label284;
                                          }
                                       }

                                       ++this.Z[var10].A;
                                    }

                                    int var36 = this.Z[var10].A;
                                    this.getClass();
                                    if (var36 > 25 + (this.K ? 10 : 0)) {
                                       this.Z[var10].A = 0;
                                    }

                                    ++var10;
                                    if (var1) {
                                       break;
                                    }
                                 }
                              }

                              if (this.J) {
                                 label250: {
                                    if (this.s.r == 0) {
                                       this.V = 1;
                                       if (!var1) {
                                          break label250;
                                       }
                                    }

                                    this.V = -1;
                                 }

                                 var10 = 0;
                                 if (var10 >= this.t) {
                                    return;
                                 }

                                 var24 = this.r[var10];
                                 break label610;
                              }

                              if (this.q != 1) {
                                 break label603;
                              }

                              if (this.S.A != -1) {
                                 break label638;
                              }

                              this.S.e = this.N.e = this.e.e = this.r[this.t - 1].e;
                              var24 = this.S;
                              var10001 = this.N;
                           }
                        }

                        var24.X = var10001.X = this.e.X = this.r[this.t - 1].X;
                        this.S.A = 0;
                        this.v = -1;
                     }

                     var10 = this.e.e - this.N.e;
                     var12 = this.e.X - this.N.X;
                     if (this.v > 0) {
                        --this.v;
                     }

                     if (this.v > 0 && !this.K || vo.v % 2 != 1) {
                        break label602;
                     }

                     if (tn.h(var10) > 0) {
                        if (var10 > 0) {
                           --this.e.e;
                           if (var1) {
                              ++this.e.e;
                           }
                        } else {
                           ++this.e.e;
                        }

                        this.r[this.t - 1].e = this.e.e;
                     }

                     if (tn.h(var12) <= 0) {
                        break label602;
                     }

                     label630: {
                        if (var12 > 0) {
                           --this.e.X;
                           if (!var1) {
                              var24arr = this.r;
                              var46 = this.t;
                              var48 = 1;
                              break label630;
                           }
                        }

                        ++this.e.X;
                        var24arr = this.r;
                        var46 = this.t;
                        var48 = 1;
                     }

                     var24arr[var46 - var48].X = this.e.X;
                     break label602;
                  }

                  var24arr[var46 - var48].X = this.e.X;
               }

               if (tn.h(var10) <= 0 && tn.h(var12) <= 0) {
                  this.v = 50 + tn.W(100);
                  this.N.e = this.S.e + 10 - tn.W(20);
                  this.N.X = this.S.X + tn.W(6);
               }
            }

            label164: {
               if (this.s.r == 0) {
                  this.V = 1;
                  if (!var1) {
                     break label164;
                  }
               }

               this.V = -1;
            }

            var10 = 0;
            if (var10 >= this.t) {
               return;
            }

            var24 = this.r[var10];
         }

         while(true) {
            int var13 = var24.e - this.s.H;
            if (var10 != this.t - 2 || tn.h(this.z[var10].e - (this.s.H + this.V * var13)) > 1) {
               this.z[var10].e = this.s.H * _9.j + this.V * var13;
            }

            this.z[var10].X = this.r[var10].X;
            ++var10;
            if (var1 || var10 >= this.t) {
               break;
            }

            var24 = this.r[var10];
         }
      }

   }

   public final void m(Graphics var1) {
      if (!this.H && this.B == -1) {
         if (_9.j > 1) {
            var1.translate(0, this.s.G);
         }

         if (this.q != 0 && !this.J && this.Z[0].e > 0 && this.Z[0].e > qq.W().u && this.Z[0].e < qq.W().u + vo.N) {
            var1.setColor(Q[m9.s]);

            for(int var2 = 0; var2 < 2; ++var2) {
               var1.drawRoundRect(this.Z[var2].e - this.Z[var2].A / 2, this.Z[var2].X - this.Z[var2].A / 4, this.Z[var2].A, this.Z[var2].A / 2, this.Z[var2].A, this.Z[var2].A);
            }
         }

         var1.setColor(a(13935, 3002244856435323406L));
         if (this.z[0].e > qq.W().u && this.z[0].e < qq.W().u + vo.N || this.z[this.t - 1].e > qq.W().u && this.z[this.t - 1].e < qq.W().u + vo.N) {
            for(int var3 = 0; var3 < this.t - 1 - this.q; ++var3) {
               if (this.z[var3 + 1].X < this.s.G + this.s.k0 + 20) {
                  var1.drawLine(this.z[var3].e, this.z[var3].X, this.z[var3 + 1].e, this.z[var3 + 1].X);
               }
            }

            if (this.q == 0 && this.z[this.t - 1].X < this.s.G + this.s.k0 + 10) {
               w1.f(this.z[this.t - 1].e, this.z[this.t - 1].X, 2, 2, 0, var1);
            }

            int var10002 = this.z[this.t - 2].e;
            int var10003 = this.z[this.t - 2].X;
            var1.drawImage(_p.K().l, var10002, var10003, 3);
            if (this.J && this.A > 0) {
               int var10001 = 0 + this.u / 3;
               var10002 = this.z[this.t - 2].e + 2;
               var10003 = this.z[this.t - 2].X + 4;
               _p.K().G.H(var10001, var10002, var10003, 0, 24, var1);
               w0 var4;
               if (vo.v % 10 > 5 && (var4 = (w0)k9.J((short)this.A)) != null) {
                  var4.K(var1, this.s.H * _9.j, this.s.G - 55 * _9.j, 3);
               }
            }
         }

         if (_9.j > 1) {
            var1.translate(0, -this.s.G);
         }
      }

   }

   static {
      int var25 = 0;
      int var45 = 0;

      long var0 = 6678479085633211978L;
      long[] var6 = new long[13];
      int var3 = 0;
      String var4 = "\u001dC=#\u0005\u0098\u008dÕý\u009f\u0004\t×²ã¥\u000e\u0087Ûw\u008a\u008d\u0098û\u009b¥iÂw\u001d»Ì%'\rC\u0019öp6Ë°ºÛÛ£Ù/Õ¼\u0092\u0094ÁÃè¦\u009br3X\u0016Ùt[Ï=7tV{ç\rj<ÙÂâè\tÀø±${ù\u0015è\u001c";
      int var5 = "\u001dC=#\u0005\u0098\u008dÕý\u009f\u0004\t×²ã¥\u000e\u0087Ûw\u008a\u008d\u0098û\u009b¥iÂw\u001d»Ì%'\rC\u0019öp6Ë°ºÛÛ£Ù/Õ¼\u0092\u0094ÁÃè¦\u009br3X\u0016Ùt[Ï=7tV{ç\rj<ÙÂâè\tÀø±${ù\u0015è\u001c".length();
      int var2 = 0;

      label20:
      while (var2 < var5 || Q == null) {
         int var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var6;
         var10001 = var3++;
         long var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
         byte var10003 = -1;

         while(true) {
            long var13 = var10002 ^ var0;
            switch (var10003) {
               case 0:
                  var10000[var10001] = var13;
                  if (var2 >= var5) {
                     a = var6;
                     b = new Integer[13];
                     Q = new int[]{a(5096, 1987094932896257934L), a(20278, 7938448082906041181L)};
                  }
                  break;
               default:
                  var10000[var10001] = var13;
                  if (var2 < var5) {
                     continue label20;
                  }

                  var4 = "\u0094~¡\u0083H\u008e\u001d\u001cÉãEªF±\u0088C";
                  var5 = "\u0094~¡\u0083H\u008e\u001d\u001cÉãEªF±\u0088C".length();
                  var2 = 0;
            }

            var10001 = var2;
            var2 += 8;
            var7 = var4.substring(var10001, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var6;
            var10001 = var3++;
            var10002 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
            var10003 = 0;
         }
      }
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1122;
      if (b[var3] == null) {
         b[var3] = new Integer((int)(a[var3] ^ var1));
      }

      return b[var3];
   }
}
